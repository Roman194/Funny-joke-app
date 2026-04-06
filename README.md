# Funny joke app
## Note
It's an app proptotype thta is ised as the 3rd prompt for the [coding agents android development compare](https://github.com/Roman194/Coding-agents-android-development-compare) research. Here in the test/* branches you can see the result of the investigated AI-agents to create the data-layer of this app

## Used features
The funny joke app uses such technologies as:
- Jetpack Compose<br/>
- Retrofit<br/>
- Moshi<br/>
- RoomDB<br/>
- Dagger Hilt<br/>
- Working with the [humor API](https://humorapi.com/)
- Working with the [duck API](https://random-d.uk/api)

## Screenshots
<img width="300" height="633" alt="Screenshot_20260404_205841" src="https://github.com/user-attachments/assets/64e711c7-7684-4ce4-939d-729a0420ad18" />
<img width="300" height="633" alt="Screenshot_20260404_210403" src="https://github.com/user-attachments/assets/00a4dfe4-ca25-41ed-a29d-768b484f7616" />

## How to run

* You need Android Studio (at least Panda) with Kotlin plugin (at least 2.0.0)
* Register on the website [humor api](https://humorapi.com/)
* Get API_KEY
* Create file `secret.properties` in the main directory
* Add your API_KEY as `HUMOR_API_KEY=<YourKey>` in this file, for example `HUMOR_API_KEY="0945degbe7c90hhfc2k7ec88d85c34dd"`
* Run -> Run 'app'
