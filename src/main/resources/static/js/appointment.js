import {
    setInPageSearchParamsFromURL,
    performSearchAndUpdatePage,
    showRescheduleFromTo
} from './appointment-utils.js';

window.addEventListener('DOMContentLoaded', () => {
    const urlQuery = new URLSearchParams(window.location.search);

    const statuses = urlQuery.getAll('status');
    const startDate = urlQuery.get('startDate');
    const endDate = urlQuery.get('endDate');
    const rescheduledFromId = urlQuery.get('rescheduledFromId');
    const rescheduledToId = urlQuery.get('rescheduledToId');

    setInPageSearchParamsFromURL(statuses, startDate, endDate);

    if (rescheduledToId && rescheduledFromId) {
        showRescheduleFromTo(rescheduledFromId, rescheduledToId);
    }

    if (statuses.length !== 0 || startDate || endDate) {
        performSearchAndUpdatePage();
        return;
    }
    document.getElementById('scheduled-cb').checked = true;
});

document.querySelector('form').addEventListener('submit', async function(event) {
    event.preventDefault();
    performSearchAndUpdatePage();
});

