
function OpenApplicationDialog(id) {
	$('#dialog-application').dialog('open');
}

function generateDigitalPrint()
{
	window.open('Japan_SECOND_Contract_1004.pdf', '_blank', 'fullscreen=no'); return false;
	
}


function updateAppStatus() {
	var gej = com.ge.japan;
	gej.config.context_path = 'blueocean';

	//
	var second = gej.second;

	//
	$(document).ready(function() {

		$('#request-evaluation_button').click(function(event) {
			var title = $('<span/>', {
				'class' : 'request-evaluation_title',
				'text' : 'ê\çûé“ñº: éRâ∫è§ìX'
			});
			var icon = $('<span/>', {
				'class' : 'request-evaluation_processing_icon',
				'text' : 'Åú'
			});

			var line = $('<br/>', {

			});
			
			var btn = $('<button/>', {
				'class' : 'request-evaluation_button',
				'text' : 'å_ñÒèëèoóÕ'
			});

			var status = $('<span/>', {
				'class' : 'request-evaluation_status',
				'text' : ' êRç∏íÜ..'
			});

			var anchor = $('<a/>', {
				'class' : 'request-evaluation_anchor',
				'title' : '[ê\çûî‘çÜ] 200002Å@[ï®åèã‡äz]Åè2,000' 
			});
			
			var img = $('<img/>', {
				'class' : 'request-evaluation_loading',
				'src' : 'images/requesting.gif'
			});

			anchor.append(title);
			anchor.append(line);
			anchor.append(img);
			anchor.append(status);
			

			var list_item = $('<li/>', {
				'class' : 'request-evaluation_list_item'
			});

			list_item.append(anchor);
			list_item.append(icon);

			var request_id = $('#request-id_textbox').val();
			list_item.on('evaluation_started', function(event) {
				console.log('[' + request_id + '] evaluation_started');

				second.request_evaluation(event.request_id, function(data) {
					list_item.trigger(new jQuery.Event('evaluation_completed', {
						message : data.message
					}));
				});
			});
			list_item.on('evaluation_completed', function(event) {
				
				icon.removeClass('request-evaluation_processing_icon');
				icon.addClass('request-evaluation_completed_icon');
				img.attr("src","images/checkbox.png");
				img.attr("height","20");
				
				status.text('â¬åà');
				anchor.attr('href', 'javascript:OpenApplicationDialog("applicatonid")');
				
				btn.on("click",generateDigitalPrint);
				anchor.append(btn);
			//	list_item.append(btn);
				
				
				console.log('[' + request_id + '] evaluation_completed');
			});

			console.log('[' + request_id + '] evaluation_start');

			list_item.trigger(new jQuery.Event('evaluation_started', {
				request_id : request_id
			}));

			$('#request-evaluation_list').append(list_item);

		});

	});

}
