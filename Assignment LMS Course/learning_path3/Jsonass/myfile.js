// Step 2: Get JSON as a string
const jsonString = `[
    {
        "name": "TechCorp",
        "location": "San Francisco",
        "employees": 500
    },
    {
        "name": "WebSoft",
        "location": "New York",
        "employees": 300
    }
]`;

// Step 4: Inspect the console log
console.log("JSON String:");
console.log(jsonString);

// Step 5: Convert JSON string to JavaScript object
const companies = JSON.parse(jsonString);

// Step 6: Display the JavaScript object
console.log("JavaScript Object:");
console.log(companies);

// Example of using the JavaScript object
companies.forEach(company => {
    console.log(`Company: ${company.name}, Location: ${company.location}, Employees: ${company.employees}`);
});