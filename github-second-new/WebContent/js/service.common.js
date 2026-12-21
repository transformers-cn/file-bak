

function buildGUDirectDebitDateMenu()
{
	
	var items = { "value": "test 1", "text": "test 2" };
	// Œ»Ý‚Ì“úŽž‚ðŽæ“¾
	var currentDate = new Date();
	var day = currentDate.getDate();
	if(day > 5)
	{
		
		
		
	}else
	{
		
	};
	
	
	var jsonResult = [{
	    "Id": 1,
	    "OrderInList": 1},
	{
	    "Id": 2,
	    "OrderInList": 2},
	{
	    "Id": 4,
	    "OrderInList": 3}
	];

	$('#last-dd').attr('enabled', 'true');
	$.each(jsonResult, function() {
	   $('#last-dd').append(
	        $("<option></option>").text(this.Id).val(this.OrderInList)
	   );
	});
	
	
	
}