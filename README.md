<h1>Cosmic Delivery</h1>
On this game you are a courier in space and you have to finish your deliveries. But you have to be careful, not all planets and routes are safe.

Fly a spaceship between planets, pick up cargo and deliver it for money. Fuel costs money and every route has a risk level. On the way, random events such as pirate attacks or fuel leaks can end the game. Spend your earnings on upgrades like weapons or an unlimited fuel tank.

<img width="1208" height="757" alt="image" src="https://github.com/user-attachments/assets/71237212-679c-4be1-b304-8560a06eb0e2" />

<img width="1212" height="750" alt="image" src="https://github.com/user-attachments/assets/3c357e11-89c2-4542-90b3-07e7898524dc" />


Just bumped into pirates...
<img width="1216" height="752" alt="image" src="https://github.com/user-attachments/assets/412665d8-e242-42a1-82e3-ebfe727deb1c" />


<h3>OOP concepts used</h3>
<ul>
<li>
<strong>Inheritance:</strong> SafePlanet and DangerousPlanet extend the abstract Planet class.
</li>
  <li>
<strong>Abstraction:</strong> the abstract Planet class and the SpaceEvent, Upgrade and Observer interfaces.
</li>
  <li>
<strong>Polymorphism:</strong> each planet overrides onArrival(), and events and upgrades are used through their interfaces.
</li>
  <li>
<strong>Encapsulation:</strong> private fields; ship state changes only through Spaceship methods.
</li>
  <li>
<strong>Observer pattern:</strong> Fuel, Money and Location observers update the UI when the ship changes.
</li>
  <li>
<strong>Factory pattern:</strong> SpaceEventFactory and UpgradeFactory create events and upgrades.
  </li>
</ul>
