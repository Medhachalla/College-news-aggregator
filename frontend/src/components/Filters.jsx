import React from "react";

export default function Filters({ allTags = [], selectedTags = [], onToggleTag, onClear }) {
  return (
    <div className="mb-4 flex flex-wrap gap-2 items-center">
      <div className="flex gap-2 items-center flex-wrap">
        {allTags.map(tag => {
          const active = selectedTags.includes(tag);
          return (
            <button
              key={tag}
              onClick={() => onToggleTag(tag)}
              className={`px-3 py-1 rounded-full border text-sm ${active ? 'bg-blue-600 text-white' : 'bg-slate-700 text-slate-200 border-slate-600'}`}
            >
              {tag}
            </button>
          );
        })}
      </div>

      <button onClick={onClear} className="ml-4 text-sm text-slate-300 underline">Clear</button>
    </div>
  );
}