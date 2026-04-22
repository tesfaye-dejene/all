//Dom manipulation
 /*const title=document.querySelector('#main-heading');
 title.style.color='red';
 console.log(title);

 const listItems=document.querySelectorAll('.list-item');
 listItems.style.fontSize='2rem';
 console.log(listItems);
for(i=0;i<listItems.length;i++){
    listItems[i].style.fontSize='2rem';
}
. document.getElementById()
const title = document.getElementById('main-heading');
console.log(title);


//2. document.getElementsByClassName()
const listItems=document.getElementsByClassName('list-items');
console.log(listItems);

//3. document.getElementsByTagName()
const listTags=document.getElementsByTagName('li');
console.log(listTags);
//4. document.querySelector()
const container=document.querySelector('div');
console.log(container);
//5. document.querySelectorAll()
*/


const ul=document.querySelector('ul');
const li=document.createElement('li');
//li.textContent='item 5';
ul.append(li);


// li.innerHTML='item 5 <span>new</span>';