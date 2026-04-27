import { useState } from "react";
import { Box, Button, TextField, Typography, Paper } from "@mui/material";
import axiosClient from "../api/axiosClient";

export default function Register() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [name, setName] = useState("");
  const [done, setDone] = useState(false);

  const handleRegister = async (e) => {
    e.preventDefault();

    await axiosClient.post("/registration", {
      email,
      password,
      name
    });

    setDone(true);
  };

  if (done) {
    return <Typography>Registration successful. Check your email.</Typography>;
  }

  return (
    <Box sx={{
      height: "100vh",
      display: "flex",
      justifyContent: "center",
      alignItems: "center",
      backgroundColor: "#f5f5f5"
    }}>
      <Paper elevation={3} sx={{ padding: 4, width: 360 }}>
        <Typography variant="h5" mb={2}>Register</Typography>

        <form onSubmit={handleRegister}>
          <TextField
            label="Name"
            fullWidth
            margin="normal"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />

          <TextField
            label="Email"
            fullWidth
            margin="normal"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />

          <TextField
            label="Password"
            type="password"
            fullWidth
            margin="normal"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <Button type="submit" variant="contained" fullWidth sx={{ mt: 2 }}>
            Register
          </Button>
        </form>
      </Paper>
    </Box>
  );
}
