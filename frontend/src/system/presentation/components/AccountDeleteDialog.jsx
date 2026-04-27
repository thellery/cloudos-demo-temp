import React from "react";
import
{
	Dialog,
	DialogTitle,
	DialogContent,
	DialogActions,
	Button
} from "@mui/material";

export default function AccountDeleteDialog ( {
	open,
	onCancel,
	onConfirm
} )
{
	return (
		<Dialog open={open} onClose={onCancel}>
			<DialogTitle>Confirm unregistration</DialogTitle>

			<DialogContent>
				Are you sure you want to unregister and delete your account?
			</DialogContent>

			<DialogActions>
				<Button onClick={onCancel}>Cancel</Button>

				<Button
					color="error"
					variant="contained"
					onClick={onConfirm}
				>
					Delete
				</Button>
			</DialogActions>
		</Dialog>
	);
}
