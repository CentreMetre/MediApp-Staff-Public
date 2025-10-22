import { /*cancelAppointment, requestReschedule,*/ showRescheduleFromTo } from './appointment-utils.js';

export function buildAppointmentCard(appointment)
{
    console.log(appointment)
    // This function builds the html for a single appointment card, which can then be used to add to the page.

    const card = document.createElement('div');
    card.className = "govuk-summary-card";

    const titleWrapper = document.createElement("div");
    titleWrapper.className = "govuk-summary-card__title-wrapper";

    const title = document.createElement("h2");
    title.className = "govuk-summary-card__title";
    title.textContent = `${appointment.title}${appointment.status === "RESCHEDULED" ? ' - Rescheduled' : ''}`;

    titleWrapper.appendChild(title);

    const actionsList = document.createElement("ul");
    actionsList.className = "govuk-summary-card__actions";

    function createActionItem()
    {
        const actionItem = document.createElement("li");
        actionItem.className = "govuk-summary-card__action";

        return actionItem
    }

    if (appointment.status === "RESCHEDULED")
    {
        const actionItem = document.createElement("li");
        actionItem.className = "govuk-summary-card__action";

        const rescheduledLink = document.createElement("a");
        rescheduledLink.className = "govuk-link govuk-link--no-visited-state";
        rescheduledLink.href = "#rescheduled-cards";
        rescheduledLink.textContent = "See Reschedule";
        rescheduledLink.addEventListener('click', function() {
            showRescheduleFromTo(appointment.id, appointment.idRescheduledTo);
        })
        actionItem.appendChild(rescheduledLink);
        actionsList.appendChild(actionItem);
    }

    function createCancelLinkButton()
    {
        const form = document.createElement("form");
        form.style = "margin: 0; padding: 0; display: inline;";
        form.method = "POST";
        form.action = `/post-proxy/appointments/cancel`;

        const appointmentIdInput = document.createElement("input");
        appointmentIdInput.type = "hidden";
        appointmentIdInput.name = "appointmentId";
        appointmentIdInput.value = appointment.id;

        const backUrlInput = document.createElement("input");
        backUrlInput.type = "hidden";
        backUrlInput.name = "backUrl";
        backUrlInput.value = window.location.href;

        const csrfTokenInput = document.createElement("input");
        csrfTokenInput.type = "hidden";
        csrfTokenInput.name = "_csrf";
        csrfTokenInput.value = getCookie("XSRF-TOKEN");

        form.appendChild(appointmentIdInput);
        form.appendChild(backUrlInput);
        form.appendChild(csrfTokenInput);

        const cancelLinkButton = document.createElement("a");
        cancelLinkButton.id = "cancel-appointment-link";
        cancelLinkButton.className = "govuk-link";
        cancelLinkButton.textContent = "Cancel Appointment";
        cancelLinkButton.role = "button";
        cancelLinkButton.href = "#";

        cancelLinkButton.addEventListener("click", (event) =>
        {
            event.preventDefault()
            form.submit()
        })

        form.appendChild(cancelLinkButton);
        return form;
    }

    function createRequestRescheduleLinkButton() {
        const form = document.createElement("form");
        form.style = "margin: 0; padding: 0; display: inline;";
        form.method = "POST";
        form.action = `/post-proxy/appointments/reschedule`;  // Adjust URL as needed

        const appointmentIdInput = document.createElement("input");
        appointmentIdInput.type = "hidden";
        appointmentIdInput.name = "appointmentId";
        appointmentIdInput.value = appointment.id;

        const backUrlInput = document.createElement("input");
        backUrlInput.type = "hidden";
        backUrlInput.name = "backUrl";
        backUrlInput.value = window.location.href;

        const csrfTokenInput = document.createElement("input");
        csrfTokenInput.type = "hidden";
        csrfTokenInput.name = "_csrf";
        csrfTokenInput.value = getCookie("XSRF-TOKEN");

        form.appendChild(appointmentIdInput);
        form.appendChild(backUrlInput);
        form.appendChild(csrfTokenInput);

        const requestRescheduleLinkButton = document.createElement("a");
        requestRescheduleLinkButton.className = "govuk-link govuk-link--no-visited-state";
        requestRescheduleLinkButton.textContent = "Request Reschedule";
        requestRescheduleLinkButton.role = "button";
        requestRescheduleLinkButton.href = "#";

        requestRescheduleLinkButton.addEventListener("click", (event) => {
            event.preventDefault();
            form.submit();
        });

        form.appendChild(requestRescheduleLinkButton);
        return form;
    }


    if (appointment.status === "SCHEDULED")
    {
        const actionItemRequestReschedule = createActionItem();
        const requestRescheduleLinkButton = createRequestRescheduleLinkButton()
        actionItemRequestReschedule.appendChild(requestRescheduleLinkButton);

        const actionItemCancel = createActionItem();
        const cancelLinkButton = createCancelLinkButton();
        actionItemCancel.appendChild(cancelLinkButton);

        actionsList.appendChild(actionItemRequestReschedule);
        actionsList.appendChild(actionItemCancel);
    }

    if (appointment.status === "RESCHEDULE_REQUESTED")
    {
        const actionItemCancel = createActionItem();
        const cancelButton = createCancelLinkButton();
        actionItemCancel.appendChild(cancelButton);
        actionsList.appendChild(actionItemCancel);
    }
    const excludeKeys = ['title']; // already used in title

    const labelOverrides = {
        dateTimeRescheduledTo: "Date and Time Rescheduled To",
        idRescheduledTo: "Rescheduled To Appointment ID",
        status: {
            "SCHEDULED": "Scheduled",
            "FULFILLED": "Attended",
            "CANCELLED": "Cancelled",
            "DID_NOT_ATTEND": "Did Not Attend",
            "RESCHEDULED": "Rescheduled",
            "RESCHEDULE_REQUESTED": "Reschedule Requested"
        }

    };

    const hideIfNull = {
        "dateTimeRescheduledTo": true,
        "idRescheduledTo": true
    };

    const cardContent = document.createElement("div");
    cardContent.className="govuk-summary-card__content";

    const summaryList = document.createElement("dl");
    summaryList.className = "govuk-summary-list";


    for (const key in appointment) {
        if (appointment.hasOwnProperty(key) && !excludeKeys.includes(key))
        {
            if (hideIfNull[key] === true && (appointment[key] === null || appointment[key] === undefined))
            {
                continue; // skip this key if it is null and should be hidden
            }

            // Format value
            let value = appointment[key];

            let displayName;
            let displayValue;

            // Handle label override
            if (typeof labelOverrides[key] === "string") {
                displayName = labelOverrides[key];
            } else if (typeof labelOverrides[key] === "object" && value != null) {
                displayName = key.replace(/([A-Z])/g, ' $1').replace(/^./, s => s.toUpperCase());
                displayValue = labelOverrides[key][value] ?? value; // fallback to raw value
            } else {
                displayName = key.replace(/([A-Z])/g, ' $1').replace(/^./, s => s.toUpperCase());
            }

            if (typeof value === 'string' && /^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}(:\d{2})?/.test(value)) {
                const date = new Date(value);
                if (!isNaN(date.getTime())) {
                    const options = {
                        weekday: 'long',
                        day: '2-digit',
                        month: '2-digit',
                        year: 'numeric',
                        hour: '2-digit',
                        minute: '2-digit',
                        hour12: false
                    };
                    value = new Intl.DateTimeFormat('en-GB', options).format(date);
                }
            }

            displayValue = displayValue !== undefined ? displayValue : value

            const summaryRow = document.createElement("div");
            summaryRow.className = "govuk-summary-list__row";

            const summaryKey = document.createElement("dt");
            summaryKey.className = "govuk-summary-list__key";
            summaryKey.textContent = displayName;

            const summaryValue = document.createElement("dd");
            summaryValue.className = "govuk-summary-list__value";
            summaryValue.textContent = displayValue;

            summaryRow.appendChild(summaryKey);
            summaryRow.appendChild(summaryValue);
            summaryList.appendChild(summaryRow);
        }
    }

    if (actionsList.children.length > 0)
    {
        titleWrapper.appendChild(actionsList);
    }
    card.appendChild(titleWrapper);
    cardContent.appendChild(summaryList);
    card.appendChild(cardContent);

    return card;
}

// TODO: Security: https://chatgpt.com/c/68778f63-c05c-800b-80e3-61fdd8fe33b0

/*            document.querySelector('a').addEventListener('click', function(event) {
                // Prevent default link behavior
                event.preventDefault();

                // Get the appointment ID from the link's data attribute
                const appointmentId = event.target.getAttribute('data-appointment-id');

                // Call the function to show reschedule details
                showRescheduleFromTo(appointmentId, appointmentId);
            });*/

export function getCookie(name) {
    const value = `; ${document.cookie}`;
    const parts = value.split(`; ${name}=`);
    if (parts.length === 2) return parts.pop().split(';').shift();
}
