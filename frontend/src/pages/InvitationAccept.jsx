import { useEffect, useState } from "react";
import { Box, Button, TextField, Typography, Paper } from "@mui/material";
import axiosClient from "../api/axiosClient";

export default function InvitationAccept() {
  const [token, setToken] = useState("");
  const [email, setEmail] = useState("");
  const [name, setName] = useState("");
  const [password, setPassword] = useState("");

  useEffect(() => {
    const params = new URLSearchParams(window.location.search);
    const t = params.get("token");
    setToken(t);

    axiosClient.post("/invitations/validate", { token: t })
      .then(res => setEmail(res.data.email));
  }, []);

  const handleAccept = async (e) => {
    e.preventDefault();

    await axiosClient.post("/invitations/accept", {
      token,
      name,
      password
    });

    window.location.href = "/login";
  };

  return (
    <Box sx={{
      height: "100vh",
      display: "flex",
      justifyContent: "center",
      alignItems: "center",
      backgroundColor: "#f5f5f5"
    }}>
      <Paper elevation={3} sx={{ padding: 4, width: 360 }}>
        <Typography variant="h5" mb={2}>Accept Invitation</Typography>

        <form onSubmit={handleAccept}>
          <TextField
            label="Email"
            fullWidth
            margin="normal"
            value={email}
            disabled
          />

          <TextField
            label="Name"
            fullWidth
            margin="normal"
            value={name}
            onChange={(e) => setName(e.target.value)}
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
            Accept Invitation
          </Button>
        </form>
      </Paper>
    </Box>
  );
}
