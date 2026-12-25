.class public final Ly/s0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Ly/b0;

.field public final synthetic f:LC/X;

.field public final synthetic g:LJ0/w;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:Ly/J0;

.field public final synthetic k:Ly/I0;

.field public final synthetic l:Ly/A;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Ly/b0;LC/X;LJ0/w;ZZLy/J0;Ly/I0;Ly/A;I)V
    .locals 0

    iput-object p1, p0, Ly/s0;->e:Ly/b0;

    iput-object p2, p0, Ly/s0;->f:LC/X;

    iput-object p3, p0, Ly/s0;->g:LJ0/w;

    iput-boolean p4, p0, Ly/s0;->h:Z

    iput-boolean p5, p0, Ly/s0;->i:Z

    iput-object p6, p0, Ly/s0;->j:Ly/J0;

    iput-object p7, p0, Ly/s0;->k:Ly/I0;

    iput-object p8, p0, Ly/s0;->l:Ly/A;

    iput p9, p0, Ly/s0;->m:I

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LV/q;

    move-object/from16 v1, p2

    check-cast v1, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    const v2, 0x32c59664

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v2, v3, :cond_0

    new-instance v2, LC/g0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    move-object v10, v2

    check-cast v10, LC/g0;

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_1

    new-instance v2, Ly/N;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    move-object v13, v2

    check-cast v13, Ly/N;

    new-instance v2, Ly/r0;

    iget-object v5, v0, Ly/s0;->e:Ly/b0;

    iget-object v6, v0, Ly/s0;->f:LC/X;

    iget-object v7, v0, Ly/s0;->g:LJ0/w;

    iget-object v11, v0, Ly/s0;->j:Ly/J0;

    iget-object v12, v0, Ly/s0;->k:Ly/I0;

    iget-boolean v8, v0, Ly/s0;->h:Z

    iget-boolean v9, v0, Ly/s0;->i:Z

    iget-object v14, v0, Ly/s0;->l:Ly/A;

    iget v15, v0, Ly/s0;->m:I

    move-object v4, v2

    invoke-direct/range {v4 .. v15}, Ly/r0;-><init>(Ly/b0;LC/X;LJ0/w;ZZLC/g0;Ly/J0;Ly/I0;Ly/N;Ly/A;I)V

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_2

    if-ne v5, v3, :cond_3

    :cond_2
    new-instance v5, LQ2/a0;

    const-string v19, "process-ZmokQxo(Landroid/view/KeyEvent;)Z"

    const/16 v20, 0x0

    const/4 v15, 0x1

    const-class v17, Ly/r0;

    const-string v18, "process"

    const/16 v21, 0x3

    move-object v14, v5

    move-object/from16 v16, v2

    invoke-direct/range {v14 .. v21}, LQ2/a0;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v5, LE2/j;

    check-cast v5, LD2/c;

    invoke-static {v5}, Landroidx/compose/ui/input/key/a;->a(LD2/c;)LV/q;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    return-object v2
.end method
