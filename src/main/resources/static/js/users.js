const API_URL = "http://localhost:8080/api/users";

document.addEventListener("DOMContentLoaded", loadUsers);

document.getElementById("userForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const user = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        age: document.getElementById("age").value
    };

    fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    })
    .then(() => {
        loadUsers();
        document.getElementById("userForm").reset();
    });
});

function loadUsers() {
    fetch(API_URL)
    .then(res => res.json())
    .then(data => {
        const container = document.getElementById("usersContainer");
        container.innerHTML = "";

        data.forEach(user => {
            container.innerHTML += `
                <div class="user-card">
                    <h4>${user.name}</h4>
                    <p><strong>Email:</strong> ${user.email}</p>
                    <p><strong>Age:</strong> ${user.age}</p>
                    <button class="delete-btn" onclick="deleteUser(${user.id})">
                        Delete
                    </button>
                </div>
            `;
        });
    });
}

function deleteUser(id) {
    fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    })
    .then(() => loadUsers());
}
