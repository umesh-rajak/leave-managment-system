<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!-- Scroll to Top Button -->
<div align="right" style="padding-right:20px;" class="scrollTop">
    <a href="javascript:void(0);" id="scroll" title="Scroll to Top"><span></span></a>
</div>
<!-- 
<footer class="footer">
    <div class="footer-inner py-2">
        <div class="container">
            <div class="row">
                <div class="col text-center">
                    &copy; 2023 REC Limited. All Rights Reserved.
                </div>
            </div>
        </div>
    </div>
</footer> -->

<!-- JavaScript Dependencies -->
<script src="js/jquery-3.3.1.slim.min.js"></script>
<script src="js/popper.min.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/preloader.js"></script>

<!-- DataTables -->
<script src="js/datatables.min.js"></script>
<script src="js/data-table/datatables.min.js"></script>
<script src="js/data-table/dataTables.bootstrap.min.js"></script>
<script src="js/data-table/dataTables.buttons.min.js"></script>
<script src="js/data-table/buttons.bootstrap.min.js"></script>
<script src="js/data-table/vfs_fonts.js"></script>
<script src="js/data-table/buttons.html5.min.js"></script>
<script src="js/data-table/buttons.print.min.js"></script>
<script src="js/data-table/buttons.colVis.min.js"></script>

<!-- Datepicker -->
<script src="js/datapicker/bootstrap-datepicker.js"></script>
<script src="js/datapicker/datepicker-active.js"></script>

<script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>


<!-- Scroll to Top Script -->
<script>
    $(document).ready(function () {
        const scrollTop = $(".scrollTop");

        $(window).scroll(function () {
            const topPos = $(this).scrollTop();
            scrollTop.css("opacity", topPos > 50 ? "1" : "0");
        });

        scrollTop.click(function () {
            $("html, body").animate({ scrollTop: 0 }, 800);
            return false;
        });
    });
    
    
/*     $(function() { 
        $( "#my_date_picker" ).datepicker({ 
            defaultDate:"01/01/2019" 
        }); 
        
    });  */
    
  

    
  /*   flatpickr("#my_date_picker", {
        enableTime: false,
        dateFormat: "Y-m-d",
        time_24hr: true,
        clickOpens: true // ensures full input field triggers the picker
      });
    
    flatpickr("#boardroom_datetime", {
      enableTime: true,
      dateFormat: "Y-m-d H:i",
      time_24hr: true,
      clickOpens: true // ensures full input field triggers the picker
    });
 
    
    flatpickr("#duration_from", {
        enableTime: true,
        noCalendar: true,
        dateFormat: "H:i",
        time_24hr: true
      });

    flatpickr("#duration_to", {
        enableTime: true,
        noCalendar: true,
        dateFormat: "H:i",
        time_24hr: true
      }); */

    
    
</script>


 <script>
    
    function toggleNav() {
        const sidebar = document.getElementById("mySidebar");
        const main = document.getElementById("main");
        sidebar.classList.toggle("closed");
        if (window.innerWidth <= 768) {
            sidebar.classList.toggle("open");
        }
    }
    
    </script>