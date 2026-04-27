import { useState } from "react";
import { Box, Button, TextField, Typography, Paper } from "@mui/material";
import { useNavigate } from "react-router-dom";
import axiosClient from "../api/axiosClient";
import { useAuth } from "../system/application/AuthenticationContext";
import { authApi } from "../system/infrastructure/authApi";

export default function Login ()
{
	const [email, setEmail] = useState( "" );
	const [password, setPassword] = useState( "" );
	const [error, setError] = useState( null );
	const navigate = useNavigate();
	const { login } = useAuth();


	const handleLogin = async ( e ) =>
	{
		e.preventDefault();
		setError( null );

		try
		{
			const data = await authApi.login( email, password );

			login( data.accessToken, data.refreshToken );

			navigate( "/dashboard" );

		} catch ( err )
		{
			setError( "Invalid email or password" );
		}
	};

	return (
		<Box
			sx={{
				height: "100vh",
				display: "flex",
				justifyContent: "center",
				alignItems: "center",
				backgroundColor: "#f5f5f5",
			}}
		>
			<Paper elevation={3} sx={{ padding: 4, width: 360 }}>
				<Typography variant="h5" mb={2}>
					AgileXpert Cloud OS Login
				</Typography>

				<form onSubmit={handleLogin}>
					<TextField
						label="Email"
						required
						fullWidth
						margin="normal"
						value={email}
						onChange={( e ) => setEmail( e.target.value )}
						InputLabelProps={{ shrink: true }}
					/>

					<TextField
						label="Password"
						type="password"
						required
						fullWidth
						margin="normal"
						value={password}
						onChange={( e ) => setPassword( e.target.value )}
						InputLabelProps={{ shrink: true }}

					/>

					{error && <Typography color="error">{error}</Typography>}

					<Button type="submit" variant="contained" fullWidth sx={{ mt: 2 }}>
						Login
					</Button>
				</form>
			</Paper>
		</Box>
	);
}
