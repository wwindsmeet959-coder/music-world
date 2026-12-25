.class public final Ly/G;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:LJ0/D;

.field public final synthetic f:LJ0/w;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:LJ0/m;

.field public final synthetic j:Ly/b0;

.field public final synthetic k:Ly/J0;

.field public final synthetic l:LC/X;

.field public final synthetic m:La0/p;


# direct methods
.method public constructor <init>(LJ0/D;LJ0/w;ZZLJ0/m;Ly/b0;Ly/J0;LC/X;La0/p;)V
    .locals 0

    iput-object p1, p0, Ly/G;->e:LJ0/D;

    iput-object p2, p0, Ly/G;->f:LJ0/w;

    iput-boolean p3, p0, Ly/G;->g:Z

    iput-boolean p4, p0, Ly/G;->h:Z

    iput-object p5, p0, Ly/G;->i:LJ0/m;

    iput-object p6, p0, Ly/G;->j:Ly/b0;

    iput-object p7, p0, Ly/G;->k:Ly/J0;

    iput-object p8, p0, Ly/G;->l:LC/X;

    iput-object p9, p0, Ly/G;->m:La0/p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    check-cast v7, LB0/i;

    iget-object v1, v0, Ly/G;->e:LJ0/D;

    sget-object v2, LB0/s;->a:[LL2/e;

    sget-object v2, LB0/q;->w:LB0/t;

    sget-object v3, LB0/s;->a:[LL2/e;

    const/16 v4, 0x10

    aget-object v4, v3, v4

    iget-object v1, v1, LJ0/D;->a:LD0/g;

    invoke-virtual {v2, v7, v1}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    iget-object v11, v0, Ly/G;->f:LJ0/w;

    sget-object v1, LB0/q;->x:LB0/t;

    const/16 v2, 0x11

    aget-object v2, v3, v2

    new-instance v2, LD0/I;

    iget-wide v14, v11, LJ0/w;->b:J

    invoke-direct {v2, v14, v15}, LD0/I;-><init>(J)V

    invoke-virtual {v1, v7, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    sget-object v13, Lq2/y;->a:Lq2/y;

    iget-boolean v12, v0, Ly/G;->g:Z

    if-nez v12, :cond_0

    sget-object v1, LB0/q;->i:LB0/t;

    invoke-virtual {v7, v1, v13}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_0
    iget-boolean v10, v0, Ly/G;->h:Z

    if-eqz v12, :cond_1

    if-nez v10, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    sget-object v2, LB0/q;->E:LB0/t;

    const/16 v4, 0x17

    aget-object v3, v3, v4

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v2, v7, v3}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    new-instance v2, Ly/A;

    iget-object v9, v0, Ly/G;->j:Ly/b0;

    const/4 v3, 0x2

    invoke-direct {v2, v9, v3}, Ly/A;-><init>(Ly/b0;I)V

    invoke-static {v7, v2}, LB0/s;->c(LB0/i;LD2/c;)V

    const/4 v8, 0x0

    if-eqz v1, :cond_2

    new-instance v1, Ly/A;

    invoke-direct {v1, v9, v7}, Ly/A;-><init>(Ly/b0;LB0/i;)V

    sget-object v2, LB0/h;->i:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v8, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v2, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    new-instance v6, Ly/F;

    iget-boolean v2, v0, Ly/G;->h:Z

    iget-boolean v3, v0, Ly/G;->g:Z

    move-object v1, v6

    move-object v4, v9

    move-object v5, v7

    move-object/from16 p1, v9

    move-object v9, v6

    move-object v6, v11

    invoke-direct/range {v1 .. v6}, Ly/F;-><init>(ZZLy/b0;LB0/i;LJ0/w;)V

    sget-object v1, LB0/h;->m:LB0/t;

    new-instance v2, LB0/a;

    invoke-direct {v2, v8, v9}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v1, v2}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    move-object/from16 p1, v9

    :goto_1
    new-instance v1, Lq/h;

    iget-object v9, v0, Ly/G;->k:Ly/J0;

    iget-object v2, v0, Ly/G;->l:LC/X;

    iget-boolean v3, v0, Ly/G;->g:Z

    move-object v4, v8

    move-object v8, v1

    move-object/from16 v5, p1

    move v6, v10

    move v10, v3

    move v3, v12

    move-object v12, v2

    move-object/from16 v16, v13

    move-object v13, v5

    invoke-direct/range {v8 .. v13}, Lq/h;-><init>(Ly/J0;ZLJ0/w;LC/X;Ly/b0;)V

    sget-object v8, LB0/h;->h:LB0/t;

    new-instance v9, LB0/a;

    invoke-direct {v9, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v8, v9}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    iget-object v1, v0, Ly/G;->i:LJ0/m;

    iget v8, v1, LJ0/m;->e:I

    new-instance v9, LC/c0;

    const/16 v10, 0xf

    invoke-direct {v9, v5, v1, v10}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object v1, LB0/q;->y:LB0/t;

    new-instance v10, LJ0/l;

    invoke-direct {v10, v8}, LJ0/l;-><init>(I)V

    invoke-virtual {v7, v1, v10}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    sget-object v1, LB0/h;->n:LB0/t;

    new-instance v8, LB0/a;

    invoke-direct {v8, v4, v9}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v1, v8}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    new-instance v1, Lv0/j0;

    iget-object v8, v0, Ly/G;->m:La0/p;

    invoke-direct {v1, v5, v8, v6}, Lv0/j0;-><init>(Ly/b0;La0/p;Z)V

    sget-object v5, LB0/h;->b:LB0/t;

    new-instance v8, LB0/a;

    invoke-direct {v8, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v5, v8}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    new-instance v1, LC/W;

    const/4 v5, 0x5

    invoke-direct {v1, v2, v5}, LC/W;-><init>(LC/X;I)V

    sget-object v5, LB0/h;->c:LB0/t;

    new-instance v8, LB0/a;

    invoke-direct {v8, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v5, v8}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    invoke-static {v14, v15}, LD0/I;->b(J)Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, LC/W;

    const/4 v5, 0x6

    invoke-direct {v1, v2, v5}, LC/W;-><init>(LC/X;I)V

    sget-object v5, LB0/h;->o:LB0/t;

    new-instance v8, LB0/a;

    invoke-direct {v8, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v5, v8}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    if-eqz v3, :cond_3

    if-nez v6, :cond_3

    new-instance v1, LC/W;

    const/4 v5, 0x7

    invoke-direct {v1, v2, v5}, LC/W;-><init>(LC/X;I)V

    sget-object v5, LB0/h;->p:LB0/t;

    new-instance v8, LB0/a;

    invoke-direct {v8, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v5, v8}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_3
    if-eqz v3, :cond_4

    if-nez v6, :cond_4

    new-instance v1, LC/W;

    const/4 v3, 0x4

    invoke-direct {v1, v2, v3}, LC/W;-><init>(LC/X;I)V

    sget-object v2, LB0/h;->q:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v4, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {v7, v2, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_4
    return-object v16
.end method
