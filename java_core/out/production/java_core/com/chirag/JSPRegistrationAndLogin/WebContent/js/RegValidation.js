function regValidation() {

	var fname = document.forms["registrationform"]["fname"];
	var lname = document.forms["registrationform"]["lname"];
	var address = document.forms["registrationform"]["address"];
	var cont = document.forms["registrationform"]["contact_no"];
	var email = document.forms["registrationform"]["email"];
	var uname = document.forms["registrationform"]["uname"];
	var password = document.forms["registrationform"]["pwd"];
	var confpassword = document.forms["registrationform"]["repwd"];

	if (fname == "" || lname == "" || address == "" || cont == ""
			|| email == "" || password == "" || confpassword == ""
			|| uname == "") {
		window.alert("Please fill the fields first !")
		return false;
	} else {
		validateFirstName(fname)
		validateLastName(lname);
		validateAddress(address);

		validateContact(cont);
		validateEmail(email);
		validatePassword(confpassword, password);

	}

}
function validateFirstName(fname) {
	var letters = /^[A-Za-z]+$/;
	if (fname.value.match(letters)) {
		return true;
	} else {
		alert('First Name must have alphabet characters only');
		fname.focus();
		return false;
	}
}
function validateLastName(lname) {
	var letters = /^[A-Za-z]+$/;
	if (lname.value.match(letters)) {
		return true;
	} else {
		alert('Last Name must have alphabet characters only');
		fname.focus();
		return false;
	}
}
function validateAddress(address) {

	var add = address.value.length;
	if (add < 10) {
		alert('address length must be greater than 10 characters..');
		address.focus();
		return false;
	}
	return true;

}
function validateContact(cont) {
	var letters = /^[0-9]+$/;
	var cont_len = cont.value.length;

	if (cont.value.match(letters)) {
	} else {
		alert('enter valid contact number(numeric)');
		return false;
	}
	if (cont_len != 10) {
		alert('contact length must be 10 digit');
		cont.focus();
		return false;
	}
}

function validateEmail(email) {
	var mailformat = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
	if (email.value.match(mailformat)) {
		return true;
	} else {
		alert("You have entered an invalid email address!");
		email.focus();
		return false;
	}
}

function validatePassword(confpassword, password) {
	// alert(confpassword.value + "<====>" + password.value)
	if (confpassword.value.match(password.value)) {
		return true;
	} else {
		alert('entered Password must be same');
		return false;
	}

}
