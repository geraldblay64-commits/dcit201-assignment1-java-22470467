# dcit201-assignment1-java--22470467-
an encapsulation assignment on mobile money wallet

## why there is  no setBalance() 
Methods like withdraw() can enforce some rules like checking if you actually have money in the account before letting you take it out

## why the class has no getPin()
The pin shows who you are. If any part of the program has access to the wallet, it could just read the PIN and use it to approve withdrawals or transfers on its own.

## what could go wrong if balance was public
Someone could withdraw money directly from the balance without ever entering a PIN or respecting the limit.Someone could also change it to a fake or negative amount.

## AI use 
I used AI(Gemini and claude) to guide me through the work with the steps  and help me correct readme mistakes.