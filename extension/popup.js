document.addEventListener('DOMContentLoaded', () => {
    chrome.tabs.query({active: true, currentWindow: true}, (tabs) => {
        const activeTab = tabs[0];
        const url = activeTab ? activeTab.url : '';
        
        // Encode URL to safe parameter
        const encodedUrl = encodeURIComponent(url);
        
        const frame = document.getElementById('appFrame');
        const loading = document.getElementById('loading');

        // Point to your running Spring Boot backend
        frame.src = `http://localhost:8080/popup?url=${encodedUrl}`;
        
        frame.onload = () => {
            loading.style.display = 'none';
            frame.hidden = false;
        };

        // Fallback for connection error (e.g., server not running)
        frame.onerror = () => {
            loading.innerHTML = "Error: Cannot connect to Backend.<br>Ensure server is running on port 8080.";
        };
    });
});
