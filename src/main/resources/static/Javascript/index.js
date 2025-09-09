
//profile popup
function showProfile(){
	console.log("profile");
	let div=document.getElementById("profile-div");
	div.style.display=div.style.display==="none"?"flex":"none";
}
//profile closing when clicking any outside display
document.addEventListener("click", function(event)
{
	let prodile_div=document.getElementById("profile-div");
	let profile=document.getElementById("profile");
	if(!prodile_div.contains(event.target) && (!profile.contains(event.target))){
		prodile_div.style.display="none";
	}
	
})


//date handling in index
// Convert any element's data-time into "x minutes/hours/days ago"
function convertRelativeTimes(selector) {
    document.querySelectorAll(selector).forEach(function (el) {
        let timeString = el.getAttribute("data-time");
        if (!timeString) return;

        let uploadDate = new Date(timeString);
        let now = new Date();

        let diffMs = now - uploadDate;
        let diffMins = Math.floor(diffMs / (1000 * 60));
        let diffHours = Math.floor(diffMins / 60);
        let diffDays = Math.floor(diffHours / 24);

        let text;
        if (diffMins < 60) {
            text = diffMins + " minutes ago";
        } else if (diffHours < 24) {
            text = diffHours + " hours ago";
        } else {
            text = diffDays + " days ago";
        }

        el.textContent = text;
    });
}

document.addEventListener("DOMContentLoaded", function () {
    // Apply to recommended video times
    convertRelativeTimes(".upload-time");

    // Apply to comment times
    convertRelativeTimes(".comment-time");
});



//subribers count in watchVideo.html
document.addEventListener("DOMContentLoaded", function () {
    const button = document.querySelector(".subscribe-btn");
    const unsubscribePopup = document.getElementById("unsubscribe-popup");
    const unsubscribeAction = document.getElementById("unsubscribeAction");

    button.addEventListener("click", function () {
        let button_text = button.textContent.trim();
        let channelId = this.getAttribute("data-channel-id");

        if (button_text === "Subscribe") {
            // Subscribe directly
            fetch(`/subscribe/${channelId}/toggle`, { method: "POST" })
            .then(res => res.json())
            .then(result => {
                if (result.status === "subscribed") {
                    button.textContent = "Subscribed";
                }
                document.getElementById("sub-count").innerText = result.count+"subscribers";
            });
        } else if (button_text === "Subscribed") {
            // Show popup for unsubscribe
            unsubscribePopup.style.display = "flex";
        }
    });

    // Handle actual Unsubscribe click inside popup
    unsubscribeAction.addEventListener("click", function () {
        let channelId = button.getAttribute("data-channel-id");
        fetch(`/subscribe/${channelId}/toggle`, { method: "POST" })
        .then(res => res.json())
        .then(result => {
            if (result.status === "unsubscribed") {
                button.textContent = "Subscribe"; // reset button
                document.getElementById("sub-count").innerText = result.count+"subscribers"; // update count
            }
            unsubscribePopup.style.display = "none"; // hide popup
        });
    });
});

// Liked Toggale
document.addEventListener("DOMContentLoaded",function(){
	let like_btn=document.querySelector(".like-btn");
	let video_id=like_btn.getAttribute("video-id");
	like_icon=like_btn.querySelector("i");
	
	like_btn.addEventListener("click",function(){
		fetch(`/video_likes/${video_id}/toggle`, {method:"POST"})
		.then(res => res.json())
		.then(result=>{
			if(result.status=="Like")
			{
					like_icon.classList.remove("fa-regular");
					like_icon.classList.add("fa-solid");
					
					document.getElementById("likes-count").innerText=result.count;
					
			}
			else
			{
				like_icon.classList.remove("fa-solid");
				like_icon.classList.add("fa-regular");
					document.getElementById("likes-count").innerText=result.count;
				
			}
		})
	})
})


// views count
document.addEventListener("DOMContentLoaded", function () {
    const player = document.getElementById("player");
    if (!player) return;

    // Get values injected by Thymeleaf
    const video_id = player.getAttribute("video_id-data");
    const checkViews = player.getAttribute("data-checkviews") === "true";

    loadVideo(video_id, checkViews);
  });

  // Views count logic
  function loadVideo(video_id, checkViews) {
    const player = document.getElementById("player");
    if (!player) return;

    // Only if user has NOT viewed
    if (!checkViews) {
      player.addEventListener("play", function onPlay() {
        fetch(`/views/${video_id}/add`, { method: "POST" })
          .then(res => res.text())
          .then(count => {
            document.getElementById("views-count").innerText = count+'views';
          })
          .catch(console.error);

        // ensure only once
        player.removeEventListener("play", onPlay);
      });
    }
  }

//comment sections 
function expandComment()
{
	document.getElementById("comment-input").style.display="none";
	document.getElementById("comment-expanded").classList.remove("hidden");
	document.getElementById("comment-textarea").focus();
}
function closeCommentBox(){
	document.getElementById("comment-expanded").classList.add("hidden");
	document.getElementById("comment-input").style.display="flex";
	document.getElementById("comment-textarea").value="";
}

const textArea=document.getElementById("comment-textarea");

textArea.addEventListener("input", function (){
	let comment_btn=document.getElementById("comment-btn");
	const video_id=comment_btn.getAttribute("vId");
	let values=document.getElementById("comment-textarea").value.trim();
	if(values!=="")
	{
			comment_btn.classList.add("active");
			comment_btn.disabled=false;
			
	}else{
		comment_btn.classList.remove("active");
		comment_btn.disabled=true;
	}
});


function addComment(){
		let comment_btn=document.getElementById("comment-btn");
		const video_id=comment_btn.getAttribute("vId");
		let values=document.getElementById("comment-textarea").value.trim();
	
			fetch(`/comments/add`, {method: "POST",
				headers:{"Content-Type":"application/json"},
				body:JSON.stringify({videoId:video_id, content:values})
			})
			.then(res=>res.text())
			.then(data=>console.log("comment saved",data));
			closeCommentBox();
}
