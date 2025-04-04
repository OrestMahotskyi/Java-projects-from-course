import './App.css'

const App = () => {
  return (
    <div className="login-container">
      <div>
        <div className="navigation">
          <h1 className="h1inforgotpass">Home</h1>
          <h1>&rarr;</h1>
          <h1>Forgot password</h1>
        </div>
        <div className="forgotPasswordh1">
          <h1>Forgot password</h1>
        </div>
        <br />
        <br />
        <br />
        <br />
        <br />
        <div className="containerForForgetPassP1">
          <div>
            <h1>Forget password</h1>
            <p>Please enter your email to reset the password</p>
            <div>
              <h1>Your Email</h1>
              <input
                placeholder="Write your Email"
                type="text"
                name="text"
                class="input"
              ></input>
            </div>
            <div>
              <button>Enter your email</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

export default App
