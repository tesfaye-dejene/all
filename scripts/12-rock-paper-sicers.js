let score=JSON.parse(localStorage.getItem('score')) || {
        wins:0,
        losses:0,
        ties:0
        };

       updateScoreElement();

       /* 
        if(score===null){
          score={
            wins:0,
            losses:0,
            ties:0
          };
        }
*/
     function autoplay() {

      setInterval(function(){
        const playerMove=pickcomputerChoice();
       playgame(playerMove);
      },1000);
      
     }  










        function playgame(playerMove){
          const computerChoice=pickcomputerChoice();
          let result='';
          if(playerMove==='scissors'){

                if(computerChoice === 'rock')
                {
                result='you lose';
                } else if(computerChoice === 'paper')
                {
                result='you win';
                } else if(computerChoice === 'scissors')
                {
                  result='tie';
                } 

          }
          else if(playerMove==='paper'){
                if(computerChoice === 'rock')
                {
                result='you win';
                } else if(computerChoice === 'paper')
                {
                result='tie';
                } else if(computerChoice === 'scissors')
                {
                  result='you lose';
                } 


          }
          else if(playerMove==='rock'){

                if(computerChoice === 'rock')
                {
                result='tie';
                } else if(computerChoice === 'paper')
                {
                result='you lose';
                } else if(computerChoice === 'scissors')
                {
                  result='you win';
                } 

          }


          if(result==='you win'){
               score.wins+=1;
          }
          else if(result==='you lose'){
           score.losses+=1;
          }
          else if(result==='tie'){
               score.ties+=1;
          }

          localStorage.setItem('score',JSON.stringify(score));
          updateScoreElement();

       

          document.querySelector('.js-result').innerHTML=result;

          document.querySelector('.js-moves').innerHTML=`you  <img src="images/${playerMove}-emoji.png" class="move-icon">  
             <img src="images/${computerChoice}-emoji.png" class="move-icon"> 
        computer`;

          
          
       

        }

function updateScoreElement(){
    document.querySelector('.js-score')
           .innerHTML=` wins:${score.wins},losses:${score.losses},tie:${score.ties}`;
}


         
         function pickcomputerChoice()
        {
         const randomNumber = Math.random();
           let computerChoice='';

         if(randomNumber >=0 && randomNumber < 1/3)
         {
         computerChoice =   'rock';
         } else if(randomNumber >= 1/3 && randomNumber < 2/3)
         {
         computerChoice='paper';
         } else if(randomNumber >= 2/3 && randomNumber < 1){
         computerChoice='scissors'; 
         }
          return computerChoice;
        }