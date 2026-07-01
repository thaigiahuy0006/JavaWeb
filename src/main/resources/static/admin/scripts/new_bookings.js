function get_bookings(search='')
{
  let xhr = new XMLHttpRequest();
  xhr.open("POST","ajax/new_bookings.php",true);
  xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');

  xhr.onload = function(){
    document.getElementById('table-data').innerHTML = this.responseText;
  }

  xhr.send('get_bookings&search='+search);
}

function confirm_payment(id) 
{
  if(confirm("Bạn chắc chắn khách đã thanh toán cho đơn này?"))
  {
    let data = new FormData();
    data.append('booking_id',id);
    data.append('confirm_payment','');

    let xhr = new XMLHttpRequest();
    xhr.open("POST","ajax/new_bookings.php",true);

    xhr.onload = function()
    {
      if(this.responseText == 1){
        alert('Đã cập nhật: ĐÃ THANH TOÁN!');
        get_bookings();
      }
      else{
        alert('Lỗi Server! Không thể cập nhật.');
      }
    }
    xhr.send(data);
  }
}

function cancel_booking(id, type) 
{
  let msg = "Bạn có chắc chắn muốn HỦY đơn này?";
  if(type === 'booked') {
      msg += " Đơn sẽ được chuyển sang mục 'Hoàn Tiền'.";
  }

  if(confirm(msg))
  {
    let data = new FormData();
    data.append('booking_id',id);
    data.append('type', type); // Gửi loại đơn (booked/pending)
    data.append('cancel_booking','');

    let xhr = new XMLHttpRequest();
    xhr.open("POST","ajax/new_bookings.php",true);

    xhr.onload = function()
    {
      if(this.responseText == 1){
        alert('Đã hủy đơn thành công!');
        get_bookings();
      }
      else{
        alert('Lỗi Server! Không thể hủy đơn.');
      }
    }
    xhr.send(data);
  }
}

window.onload = function(){
  get_bookings();
}