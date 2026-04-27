import React from "react";
import
{
	Dialog,
	DialogTitle,
	DialogContent,
	DialogActions,
	Button
} from "@mui/material";

export default function DeleteListItemDialog ( {
	open,
	target,
	onCancel,
	onConfirm
} )
{
	return (
		<Dialog open={open} onClose={onCancel}>
			<DialogTitle>Confirm deletion</DialogTitle>

			<DialogContent>
				Are you sure you want to delete this {target?.type}?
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
