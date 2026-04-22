async function checkPositions() {
    try {
        const response = await fetch('http://localhost:8080/api/v1/positions');
        if (!response.ok) throw new Error('Status: ' + response.status);
        const data = await response.json();
        console.log(JSON.stringify(data, null, 2));
    } catch (error) {
        console.error('Error fetching positions:', error.message);
    }
}

checkPositions();
