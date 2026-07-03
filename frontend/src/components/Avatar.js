import React from 'react';

export default function Avatar({ name = '', status, size = '' }) {
  const initial = name.charAt(0).toUpperCase();
  const colors = ['#6c63ff','#f59e0b','#10b981','#ef4444','#3b82f6','#8b5cf6'];
  const color = colors[name.charCodeAt(0) % colors.length];

  return (
    <div className={`avatar ${size}`} style={{ background: color }}>
      {initial}
      {status !== undefined && (
        <span className={`status-dot ${status === 'ONLINE' ? 'online' : 'offline'}`} />
      )}
    </div>
  );
}
