jQuery( function( $ )
{
	// ƒŠ[ƒXorƒ[ƒ“
	$( '.gesecond-switch-content._dummy_01-2' ).hide();
	$( 'input[name="_dummy_01"]:radio' )
		.change( function()
		{
			$( '.gesecond-switch-content' ).hide();
			$( '.gesecond-switch-content.' + $( 'input[name="_dummy_01"]:checked' ).val() ).show();
		} );
} );
