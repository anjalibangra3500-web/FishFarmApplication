 async function loadDashboard() {
     try {
         const response = await fetch("http://localhost:9090/api/admin/dashboard", {
             method: "GET",
             headers: {
                 "Authorization": "Basic " + btoa("admin:admin123") // replace with your admin username:password
             }
         });

         if (!response.ok) {
             throw new Error("HTTP error! status: " + response.status);
         }

         const data = await response.json();
         console.log(data); // Check in browser console

         // Map backend fields to frontend
         document.getElementById("employees").innerText = data.totalEmployees;
         document.getElementById("fishes").innerText = data.totalFishes;
         document.getElementById("feeds").innerText = data.totalFeeds;
         document.getElementById("revenue").innerText = data.totalRevenue;

     } catch (error) {
         console.error("Dashboard Error:", error);
     }
 }

 loadDashboard();