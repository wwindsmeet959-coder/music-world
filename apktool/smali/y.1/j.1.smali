.class public final Ly/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LD2/c;

.field public final synthetic g:LV/q;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:LD0/J;

.field public final synthetic k:Ly/a0;

.field public final synthetic l:Ly/Z;

.field public final synthetic m:Z

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:LC/r;

.field public final synthetic q:LD2/c;

.field public final synthetic r:Ls/i;

.field public final synthetic s:Lc0/p;

.field public final synthetic t:LD2/f;

.field public final synthetic u:I

.field public final synthetic v:I

.field public final synthetic w:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;III)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, Ly/j;->e:Ljava/lang/String;

    move-object v1, p2

    iput-object v1, v0, Ly/j;->f:LD2/c;

    move-object v1, p3

    iput-object v1, v0, Ly/j;->g:LV/q;

    move v1, p4

    iput-boolean v1, v0, Ly/j;->h:Z

    move v1, p5

    iput-boolean v1, v0, Ly/j;->i:Z

    move-object v1, p6

    iput-object v1, v0, Ly/j;->j:LD0/J;

    move-object v1, p7

    iput-object v1, v0, Ly/j;->k:Ly/a0;

    move-object v1, p8

    iput-object v1, v0, Ly/j;->l:Ly/Z;

    move v1, p9

    iput-boolean v1, v0, Ly/j;->m:Z

    move v1, p10

    iput v1, v0, Ly/j;->n:I

    move v1, p11

    iput v1, v0, Ly/j;->o:I

    move-object v1, p12

    iput-object v1, v0, Ly/j;->p:LC/r;

    move-object v1, p13

    iput-object v1, v0, Ly/j;->q:LD2/c;

    move-object/from16 v1, p14

    iput-object v1, v0, Ly/j;->r:Ls/i;

    move-object/from16 v1, p15

    iput-object v1, v0, Ly/j;->s:Lc0/p;

    move-object/from16 v1, p16

    iput-object v1, v0, Ly/j;->t:LD2/f;

    move/from16 v1, p17

    iput v1, v0, Ly/j;->u:I

    move/from16 v1, p18

    iput v1, v0, Ly/j;->v:I

    move/from16 v1, p19

    iput v1, v0, Ly/j;->w:I

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v17, p1

    check-cast v17, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, Ly/j;->u:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v18

    iget v1, v0, Ly/j;->v:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v19

    iget-object v14, v0, Ly/j;->r:Ls/i;

    iget v1, v0, Ly/j;->w:I

    move/from16 v20, v1

    iget-object v1, v0, Ly/j;->e:Ljava/lang/String;

    iget-object v2, v0, Ly/j;->f:LD2/c;

    iget-object v3, v0, Ly/j;->g:LV/q;

    iget-boolean v4, v0, Ly/j;->h:Z

    iget-boolean v5, v0, Ly/j;->i:Z

    iget-object v6, v0, Ly/j;->j:LD0/J;

    iget-object v7, v0, Ly/j;->k:Ly/a0;

    iget-object v8, v0, Ly/j;->l:Ly/Z;

    iget-boolean v9, v0, Ly/j;->m:Z

    iget v10, v0, Ly/j;->n:I

    iget v11, v0, Ly/j;->o:I

    iget-object v12, v0, Ly/j;->p:LC/r;

    iget-object v13, v0, Ly/j;->q:LD2/c;

    iget-object v15, v0, Ly/j;->s:Lc0/p;

    move-object/from16 p1, v1

    iget-object v1, v0, Ly/j;->t:LD2/f;

    move-object/from16 v16, v1

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v20}, Ly/k;->a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
