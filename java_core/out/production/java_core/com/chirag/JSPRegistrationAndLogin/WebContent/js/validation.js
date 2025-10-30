
function myFill() {

	var username = document.forms["loginform"]["unm"].value;
	var password = document.forms["loginform"]["pwd"].value;

	if (username == "" || password == "") {

		window.alert("Enter valid username and password");
		return false;
	} else {
		return true;
	}

}
