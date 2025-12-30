(function ($) {
    //    "use strict";


    /*  Data Table
    -------------*/


    $('#bootstrap-data-table').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
    });
	
	$('#printer-records').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                paging: false,
                dom: 'Bfrtip',
                buttons: [
                        'copy', 'csv', 'pdf', 'print'
                    ]
    });
    $('#cartridge-records').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                searching: false, 
                paging: false, 
                info: false
    });
    $('#printer-records-add').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                searching: false, 
                paging: false, 
                info: false
    });
    
    $('#printer-records1').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                paging: false,
                searching: true

    });
    $('#printer-records2').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                paging: false,
                searching: true
    });
    $('#printer-records3').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
		responsive:true,
                paging: false,
                searching: true

    });
	
	$('#convence-records').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
    });
	$('#convenceEmprecords').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
    });
	$('#convenceEmpinfo').DataTable({
        lengthMenu: [[10, 20, 50, -1], [10, 20, 50, "All"]],
    });



    $('#bootstrap-data-table-export').DataTable({
        dom: 'lBfrtip',
        lengthMenu: [[10, 25, 50, -1], [10, 25, 50, "All"]],
        buttons: [
            'copy', 'csv', 'excel', 'pdf', 'print'
        ]
    });
	
	$('#row-select').DataTable( {
			initComplete: function () {
				this.api().columns().every( function () {
					var column = this;
					var select = $('<select class="form-control"><option value=""></option></select>')
						.appendTo( $(column.footer()).empty() )
						.on( 'change', function () {
							var val = $.fn.dataTable.util.escapeRegex(
								$(this).val()
							);
	 
							column
								.search( val ? '^'+val+'$' : '', true, false )
								.draw();
						} );
	 
					column.data().unique().sort().each( function ( d, j ) {
						select.append( '<option value="'+d+'">'+d+'</option>' )
					} );
				} );
			}
		} );






})(jQuery);