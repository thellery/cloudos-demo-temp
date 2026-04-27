import { Box } from "@mui/material";

const STATUS_COLORS = {
	ACCEPTED: "#4caf50",   // green
	PENDING: "#ff9800",    // orange
	EXPIRED: "#f44336"     // red
};

export default function StatusBadge ( { status } )
{
	const color = STATUS_COLORS[status] || "#9e9e9e";

	return (
		<Box
			sx={{
				display: "inline-block",
				px: 1,
				py: 0.3,
				fontSize: "0.75rem",
				fontWeight: 600,
				borderRadius: 1,
				bgcolor: color,
				color: "white",
				textTransform: "uppercase",
				letterSpacing: 0.5
			}}
		>
			{status}
		</Box>
	);
}
