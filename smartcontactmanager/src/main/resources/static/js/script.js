const toggleSidebar = () => {

	if ($('.sidebar').is(":visible")) {

		$(".sidebar").css("display", "none");
		$(".content").css("margin-left", "0%");
	}
	else {
		$(".sidebar").css("display", "block");
		$(".content").css("margin-left", "20%");
	}

};


const search = () => {
	// console.log("searching...");

	let query = $("#search-input").val();
	console.log(query);

	if (query == "") {
		$(".search-result").hide();
	}
	else {
		// search 
		console.log(query);

		// sending request to server 
		let url = `http://localhost:8080/search/${query}`;

		fetch(url)
			.then((response) => {
				return response.json();
			})
			.then((data) => {
				// data.... 
				// console.log(data);


				if(data == "") {

					let text = `<p class='text-danger'>No contacts found!!</p>`;

					$(".search-result").html(text);
					$(".search-result").show();

				} else {
					let text = `<div class='list-group'>`;

					data.forEach((contact) => {
						text += `<a href='/user/${contact.cId}/contact' class='list-group-item list-group-action'>${contact.name}</a>`
					});

					text += `</div>`;

					$(".search-result").html(text);
					$(".search-result").show();
				}


			});
	}
}