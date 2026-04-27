import { useState, useEffect } from "react";
import
{
	Box,
	Paper,
	Typography,
	TextField,
	Button,
	Divider
} from "@mui/material";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";
import { useToast } from "../application/ToastContext";
import { useAuth } from "../application/AuthenticationContext";
import { accountApi } from "../infrastructure/accountApi";
import AccountDeleteDialog from "./components/AccountDeleteDialog"
import { useSystem } from "../application/SystemContext";

export default function AccountSettings ( { onLogout } )
{
	const { actions: systemActions } = useSystem();
	const [deleteOpen, setDeleteOpen] = useState( false );

	const toast = useToast();
	const { updateUser } = useAuth();

	const [form, setForm] = useState( {
		email: "",
		fullName: "",
		creationTime: "",
		inviterUser: ""
	} );

	useEffect( () =>
	{
		accountApi.getAccount().then( ( res ) =>
		{
			setForm( res );
		} );
	}, [] );

	const handleChange = ( field ) => ( event ) =>
	{
		setForm( { ...form, [field]: event.target.value } );
	};

	const handleSave = () =>
	{
		accountApi
			.updateAccount( { fullName: form.fullName, email: form.email } )
			.then( () =>
			{
				// toast.afterSuccess( "Account information updated successfully" );
				updateUser( { fullName: form.fullName, email: form.email } );
			} );
	};

	const validateNotBlank = ( value ) =>
	{
		if ( !value.trim() ) return "Cannot be blank";
		return null;
	};

	const validateEmail = ( value ) =>
	{
		let error = validateNotBlank( value );
		if ( error ) return error;
		if ( !/^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/.test( value ) )
			return "Invalid email address";
		return null;
	};

	const handleDelete = async () =>
	{
		// TODO: Fix error handling, logout should not be called here
		await systemActions.deleteAccount();
		onLogout();
	};

	return (
		<Paper
			elevation={3}
			sx={{
				maxWidth: 600,
				mx: "auto",
				mt: 3,
				p: 3,
				borderRadius: 2
			}}
		>
			<Box sx={{ display: "flex", alignItems: "center", gap: 1, mb: 2 }}>
				<AccountCircleIcon color="primary" fontSize="large" />
				<Typography variant="h6" fontWeight={600}>
					Account Information
				</Typography>
			</Box>

			<Divider sx={{ mb: 2 }} />

			<Typography variant="body2" sx={{ mb: 2 }} textAlign="justify">
				Here you can view and update your basic account information, such as
				your full name or e-mail address.
			</Typography>

			<TextField
				label="Email"
				fullWidth
				margin="normal"
				size="small"
				value={form.email}
				onChange={handleChange( "email" )}
				InputLabelProps={{ shrink: true }}
				error={!!validateEmail( form.email )}
				helperText={validateEmail( form.email ) || ""}
			/>

			<TextField
				label="Full Name"
				required
				fullWidth
				margin="normal"
				size="small"
				value={form.fullName}
				onChange={handleChange( "fullName" )}
				InputLabelProps={{ shrink: true }}
				error={!!validateNotBlank( form.fullName )}
				helperText={validateNotBlank( form.fullName ) || ""}
			/>

			<TextField
				label="Created At"
				fullWidth
				margin="normal"
				size="small"
				value={
					form.creationTime
						? new Date( form.creationTime ).toLocaleString()
						: ""
				}
				disabled
				InputLabelProps={{ shrink: true }}
			/>

			<TextField
				label="Invited By"
				fullWidth
				margin="normal"
				size="small"
				value={form.inviterUser}
				InputLabelProps={{ shrink: true }}
				disabled
			/>

			<Box sx={{ display: "flex", justifyContent: "flex-end", mt: 3, gap: 1 }}>
				<Button variant="contained" onClick={handleSave}>
					Save
				</Button>
				<Button variant="contained" color="error" onClick={() => setDeleteOpen( true )}>
					Delete
				</Button>
			</Box>

			<AccountDeleteDialog
				open={deleteOpen}
				onCancel={() => setDeleteOpen( false )}
				onConfirm={handleDelete}
			/>
		</Paper>
	);
}
