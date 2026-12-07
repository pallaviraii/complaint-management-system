var url = "/api/complaints";
var editId = null;

async function loadComplaints() {
  var response = await fetch(url);
  var complaints = await response.json();

  var rows = "";
  for (var i = 0; i < complaints.length; i++) {
    var c = complaints[i];

    var status = c.status;
    if (status == null) {
      status = "PENDING";
    }

    rows = rows + "<tr>" +
      "<td>" + c.id + "</td>" +
      "<td>" + c.name + "</td>" +
      "<td>" + c.email + "</td>" +
      "<td>" + c.subject + "</td>" +
      "<td>" + status + "</td>" +
      "<td>" +
        "<button onclick=\"editComplaint(" + c.id + ")\">Edit</button> " +
        "<button onclick=\"changeStatus(" + c.id + ", 'RESOLVED')\">Mark Resolved</button> " +
        "<button onclick=\"deleteComplaint(" + c.id + ")\">Delete</button>" +
      "</td>" +
      "</tr>";
  }

  document.getElementById("tableBody").innerHTML = rows;
}

async function saveComplaint() {
  var name = document.getElementById("name").value;
  var email = document.getElementById("email").value;
  var subject = document.getElementById("subject").value;

  if (name == "" || email == "" || subject == "") {
    alert("Please fill all the fields");
    return;
  }

  var complaint = { name: name, email: email, subject: subject };
  var response;

  if (editId == null) {
    // ADD a new complaint
    response = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(complaint)
    });

    if (response.ok) {
      alert("Complaint submitted successfully!");
    } else {
      alert("Something went wrong. Complaint was not submitted.");
      return;
    }
  } else {
    // UPDATE an existing complaint
    response = await fetch(url + "/" + editId, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(complaint)
    });

    if (response.ok) {
      alert("Complaint updated successfully!");
    } else {
      alert("Something went wrong. Complaint was not updated.");
      return;
    }
  }

  cancelEdit();
  loadComplaints();
}

async function editComplaint(id) {
  var response = await fetch(url + "/" + id);
  var c = await response.json();

  document.getElementById("name").value = c.name;
  document.getElementById("email").value = c.email;
  document.getElementById("subject").value = c.subject;

  editId = id;

  document.getElementById("formTitle").innerHTML = "Edit Complaint (ID " + id + ")";
  document.getElementById("saveBtn").innerHTML = "Update";
  document.getElementById("cancelBtn").style.display = "inline";
}

function cancelEdit() {
  editId = null;

  document.getElementById("name").value = "";
  document.getElementById("email").value = "";
  document.getElementById("subject").value = "";

  document.getElementById("formTitle").innerHTML = "Add Complaint";
  document.getElementById("saveBtn").innerHTML = "Submit";
  document.getElementById("cancelBtn").style.display = "none";
}

async function changeStatus(id, newStatus) {
  await fetch(url + "/" + id + "/status?status=" + newStatus, { method: "PATCH" });
  loadComplaints();
}

async function deleteComplaint(id) {
  var sure = confirm("Do you want to delete this complaint?");
  if (sure) {
    await fetch(url + "/" + id, { method: "DELETE" });
    loadComplaints();
  }
}

loadComplaints();