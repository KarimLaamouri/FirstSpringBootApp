$(document).ready(function () {
            // Toggle fields based on radio selection
            $('input[name="clientType"]').change(function () {
                if ($('#existingClient').is(':checked')) {
                    $('#existingClientFields').show();
                    $('#newClientFields').hide();
                    $('#newCin, #newNom, #newPrenom').removeAttr('required');
                    $('#clientCin').attr('required', true);
                } else {
                    $('#existingClientFields').hide();
                    $('#newClientFields').show();
                    $('#newCin, #newNom, #newPrenom').attr('required', true);
                    $('#clientCin').removeAttr('required');
                }
            });

            // Validate form
			 $("form").submit(function(event) {
			        if ($('#existingClient').is(':checked')) {
			            if (!$('#clientCinHidden').val()) {
			                Swal.fire('Error!', 'Please select a valid client from the autocomplete list.', 'error');
			                event.preventDefault();
			                return false;
			            }
			            
			            // Make sure the hidden field's value is assigned to the name attribute expected by controller
			            $('input[name="clientCin"]').val($('#clientCinHidden').val());
			        } else if ($('#newClient').is(':checked')) {
			            if (!$('#newCin').val() || !$('#newNom').val() || !$('#newPrenom').val()) {
			                Swal.fire('Error!', 'Please fill all client details.', 'error');
			                event.preventDefault();
			                return false;
			            }
			            
			            // For new client, set the CIN from new client field
			            $('input[name="clientCin"]').val($('#newCin').val());
			        }
			    });
			});