let add_tour_form = document.getElementById('add_tour_form');

add_tour_form.addEventListener('submit', function(e){
    e.preventDefault();
    let data = new FormData();
    data.append('add_tour', '');
    data.append('name', add_tour_form.elements['name'].value);
    data.append('location', add_tour_form.elements['location'].value);
    data.append('price', add_tour_form.elements['price'].value);
    data.append('duration', add_tour_form.elements['duration'].value);
    data.append('desc', add_tour_form.elements['desc'].value);

    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.onload = function(){
        var myModal = document.getElementById('add-tour');
        var modal = bootstrap.Modal.getInstance(myModal);
        modal.hide();
        
        if(this.responseText == 1){
            alert('success', 'Đã thêm Tour mới!');
            add_tour_form.reset();
            get_all_tours();
        } else {
            alert('error', 'Lỗi Server!');
        }
    }
    xhr.send(data);
});

function get_all_tours(){
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    xhr.onload = function(){ document.getElementById('tour-data').innerHTML = this.responseText; }
    xhr.send('get_all_tours');
}

function toggle_status(id, val){
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    xhr.onload = function(){
        if(this.responseText==1){ alert('success','Đã cập nhật!'); get_all_tours(); }
        else { alert('error','Lỗi!'); }
    }
    xhr.send('toggle_status='+id+'&value='+val);
}

let add_image_form = document.getElementById('add_image_form');
add_image_form.addEventListener('submit', function(e){
    e.preventDefault();
    let data = new FormData();
    data.append('image', add_image_form.elements['image'].files[0]);
    data.append('tour_id', add_image_form.elements['tour_id'].value);
    data.append('add_image', '');
    
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.onload = function(){
        if(this.responseText == 1){
            alert('success','Đã thêm ảnh!');
            // Load lại danh sách ảnh nhưng cần tên tour
            // Tạm thời để string rỗng nếu không muốn sửa nhiều
            tour_images(add_image_form.elements['tour_id'].value, document.querySelector('#tour-images .modal-title').innerText); 
            add_image_form.reset();
        } else {
            alert('error','Lỗi upload ảnh!');
        }
    }
    xhr.send(data);
});

function tour_images(id, rname){
    document.querySelector('#tour-images .modal-title').innerText = rname;
    add_image_form.elements['tour_id'].value = id;
    
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    xhr.onload = function(){ document.getElementById('tour-image-data').innerHTML = this.responseText; }
    xhr.send('get_tour_images='+id);
    
    // Kiểm tra xem modal đã mở chưa, nếu chưa thì mới show
    // Để tránh lỗi show 2 lần backdrop
    var myModalEl = document.getElementById('tour-images');
    var modal = bootstrap.Modal.getInstance(myModalEl);
    if (!modal) {
        modal = new bootstrap.Modal(myModalEl);
        modal.show();
    }
}

function rem_image(img_id, tour_id){
    let data = new FormData();
    data.append('image_id', img_id);
    data.append('tour_id', tour_id);
    data.append('rem_image', '');
    
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.onload = function(){
        if(this.responseText == 1){ 
            alert('success', 'Đã xóa ảnh!'); 
            // Giữ lại tên tour đang hiển thị trên modal
            let currentTitle = document.querySelector('#tour-images .modal-title').innerText;
            tour_images(tour_id, currentTitle); 
        }
        else { alert('error', 'Xóa thất bại!'); }
    }
    xhr.send(data);
}

function thumb_image(img_id, tour_id){
    let data = new FormData();
    data.append('image_id', img_id);
    data.append('tour_id', tour_id);
    data.append('thumb_image', '');
    
    let xhr = new XMLHttpRequest();
    xhr.open("POST", "ajax/tours.php", true);
    xhr.onload = function(){
        if(this.responseText == 1){ 
            alert('success', 'Đã chọn ảnh bìa!'); 
            let currentTitle = document.querySelector('#tour-images .modal-title').innerText;
            tour_images(tour_id, currentTitle); 
        }
        else { alert('error', 'Lỗi!'); }
    }
    xhr.send(data);
}

function remove_tour(tour_id){
    if(confirm("Bạn có chắc chắn muốn xóa Tour này không?")){
        let data = new FormData();
        data.append('tour_id', tour_id);
        data.append('remove_tour', '');
        
        let xhr = new XMLHttpRequest();
        xhr.open("POST", "ajax/tours.php", true);
        xhr.onload = function(){
            if(this.responseText == 1){ alert('success', 'Đã xóa Tour!'); get_all_tours(); }
            else { alert('error', 'Xóa thất bại!'); }
        }
        xhr.send(data);
    }
}

window.onload = function(){ get_all_tours(); }