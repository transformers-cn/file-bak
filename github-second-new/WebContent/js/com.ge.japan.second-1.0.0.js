//
//
//

(function(gej, undefined) {

	gej.second = {
		request_evaluation : function(storeId, token, callback) {
			var url = "UWList.do?token=" + token;
			(function polling() {
				$.getJSON(url, function(data) {
					callback(data);
					setTimeout(polling, 30000);
				}).fail(function(xhr, status, error) {
					console.log("error: " + error);
				});
			})();
		}

	};

}(com.ge.japan));
