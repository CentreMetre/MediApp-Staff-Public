import { buildAppointmentCard } from './appointment-card.js';

let appointment = []; // cache for fetched appointments

export function setInPageSearchParamsFromURL(statuses, startDate, endDate) {
    const checkboxes = document.querySelectorAll('input[name="appointmentStatus"]');

    if (statuses.length !== 0) {
        document.getElementById('scheduled-cb').checked = false; // uncheck scheduled by default
        checkboxes.forEach(cb => {
            cb.checked = statuses.includes(cb.value);
        });
    }

    if (startDate) {
        const [year, month, day] = startDate.split('-');
        document.getElementById('start-date-day').value = day || '';
        document.getElementById('start-date-month').value = month || '';
        document.getElementById('start-date-year').value = year || '';
    }

    if (endDate) {
        const [year, month, day] = endDate.split('-');
        document.getElementById('end-date-day').value = day || '';
        document.getElementById('end-date-month').value = month || '';
        document.getElementById('end-date-year').value = year || '';
    }
}

export async function performSearchAndUpdatePage() {
    document.getElementById("search-button").disabled = true;

    let searchingInterval = startSearchingAnimation('searching-confirmation');

    const checkedStatusElems = document.querySelectorAll('input[name="appointmentStatus"]:checked');
    const statuses = Array.from(checkedStatusElems).map(elem => elem.value);

    const startDay = document.getElementById('start-date-day').value;
    const startMonth = document.getElementById('start-date-month').value;
    const startYear = document.getElementById('start-date-year').value;

    const endDay = document.getElementById('end-date-day').value;
    const endMonth = document.getElementById('end-date-month').value;
    const endYear = document.getElementById('end-date-year').value;

    const startDate = (startDay && startMonth && startYear)
        ? `${startYear.padStart(4, '0')}-${startMonth.padStart(2, '0')}-${startDay.padStart(2, '0')}`
        : null;

    const endDate = (endDay && endMonth && endYear)
        ? `${endYear.padStart(4, '0')}-${endMonth.padStart(2, '0')}-${endDay.padStart(2, '0')}`
        : null;

    const params = new URLSearchParams(window.location.search);

    params.delete('status');

    if (statuses.length === 0) {
        statuses.push('SCHEDULED', 'FULFILLED', 'CANCELLED', 'DID_NOT_ATTEND', 'RESCHEDULED', 'RESCHEDULE_REQUESTED');
    }
    statuses.forEach(status => params.append('status', status));

    if (startDate) params.set('startDate', startDate);
    if (endDate) params.set('endDate', endDate);

    history.pushState(null, '', '/appointments?' + params.toString());

    appointment = [];
    try {
        const response = await fetch('/api/appointments/search?' + params.toString());
        const data = await response.json();

        appointment = data;
        clearInterval(searchingInterval);
        document.getElementById('searching-confirmation').textContent = `Search complete. Found ${data.length} appointments for selected criteria.`;
        document.getElementById("search-button").disabled = false;

        if (data.length === 0) {
            document.getElementById('searching-confirmation').innerHTML = '<p class="govuk-body">No appointment found for the selected criteria.</p>';
            return;
        }

        const container = document.getElementById('appointment-container');
        while (container.firstChild) {
            container.removeChild(container.firstChild);
        }
        data.forEach(appt => {
            container.appendChild(buildAppointmentCard(appt));
        });

    } catch (error) {
        clearInterval(searchingInterval);
        console.error('Error fetching appointment:', error);
        document.getElementById('searching-confirmation').textContent = 'An error occurred while searching.';
    }
    document.getElementById("search-button").disabled = false;
}

export function startSearchingAnimation(elementId) {
    const confirmation = document.getElementById(elementId);
    let dots = '';
    let intervalId = setInterval(() => {
        dots = dots.length < 3 ? dots + '.' : '';
        confirmation.textContent = 'Searching' + dots;
    }, 500);

    return intervalId;
}

export async function showRescheduleFromTo(rescheduledFromId, rescheduledToId) {
    const contId = 'rescheduled-cards';
    const searchAnimation = startSearchingAnimation(contId);
    let container = document.getElementById(contId);
    container.hidden = false;

    while (container.firstChild) {
        container.removeChild(container.firstChild);
    }

    function createGovukBodyParagraph(text) {
        const p = document.createElement('p');
        p.className = 'govuk-body';
        p.textContent = text;
        return p;
    }

    let fromAppointment;
    for (const appt of appointment) {
        if (appt.id === rescheduledFromId) {
            fromAppointment = appt;
            break;
        }
    }
    if (fromAppointment === undefined) {
        try {
            fromAppointment = await queryAppointmentById(rescheduledFromId);
        } catch (error) {
            clearInterval(searchAnimation);
            console.error('Error fetching rescheduled appointment:', error);
            container.appendChild(createGovukBodyParagraph(error.toString()));
            return;
        }
    }

    let toAppointment;
    for (const appt of appointment) {
        if (appt.id === rescheduledToId) {
            toAppointment = appt;
            break;
        }
    }
    if (toAppointment === undefined) {
        try {
            toAppointment = await queryAppointmentById(rescheduledToId);
        } catch (error) {
            clearInterval(searchAnimation);
            console.error('Error fetching rescheduled appointment:', error);
            container.appendChild(createGovukBodyParagraph(error.toString()));
            return;
        }
    }

    clearInterval(searchAnimation);

    if (toAppointment) {
        const fromHeadingDiv = document.createElement('div');
        fromHeadingDiv.className = 'govuk-body';
        const fromH1 = document.createElement('h1');
        fromH1.className = 'govuk-heading-l';
        fromH1.textContent = 'Rescheduled From';
        fromHeadingDiv.appendChild(fromH1);
        container.appendChild(fromHeadingDiv);

        container.appendChild(buildAppointmentCard(fromAppointment));

        const toHeadingDiv = document.createElement('div');
        toHeadingDiv.className = 'govuk-body';
        const toH2 = document.createElement('h2');
        toH2.className = 'govuk-heading-m';
        toH2.style.textAlign = 'center';
        toH2.appendChild(document.createTextNode('Rescheduled To'));
        toH2.appendChild(document.createElement('br'));
        toH2.appendChild(document.createTextNode('⇓'));
        toHeadingDiv.appendChild(toH2);
        container.appendChild(toHeadingDiv);

        container.appendChild(buildAppointmentCard(toAppointment));

        const hr = document.createElement('hr');
        hr.className = 'govuk-section-break govuk-section-break--xl govuk-section-break--visible';
        container.appendChild(hr);

        const url = new URL(window.location);
        url.searchParams.set("rescheduledFromId", rescheduledFromId);
        url.searchParams.set("rescheduledToId", rescheduledToId);
        history.pushState(null, '', url);
        return;
    }

    container.appendChild(createGovukBodyParagraph('Could not find rescheduled to appointment. Please contact your doctors to ensure no appointment is missed or delayed.'));
}

async function queryAppointmentById(id) {
    const response = await fetch(`/api/appointments/${id}`);
    const json = await response.json();

    if (!response.ok) {
        throw new Error(`Failed to fetch appointment with ID ${id}: ${json.message || 'Failed to fetch appointment: Could not retrieve error message.'}`);
    }

    return json;
}