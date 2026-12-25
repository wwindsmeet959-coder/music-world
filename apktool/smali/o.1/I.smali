.class public final Lo/I;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Float;Lo/E;Ljava/lang/Float;Lo/D;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lo/I;->e:I

    .line 1
    iput-object p1, p0, Lo/I;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo/I;->h:Ljava/lang/Object;

    iput-object p3, p0, Lo/I;->g:Ljava/lang/Object;

    iput-object p4, p0, Lo/I;->i:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ly/b0;La0/p;LJ0/m;LA/h;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lo/I;->e:I

    .line 2
    iput-object p1, p0, Lo/I;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo/I;->g:Ljava/lang/Object;

    iput-object p3, p0, Lo/I;->h:Ljava/lang/Object;

    iput-object p4, p0, Lo/I;->i:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lo/I;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lo/I;->f:Ljava/lang/Object;

    check-cast v0, Ly/b0;

    invoke-virtual {v0}, Ly/b0;->b()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo/I;->g:Ljava/lang/Object;

    check-cast v0, La0/p;

    invoke-virtual {v0}, La0/p;->b()V

    :cond_0
    iget-object v0, p0, Lo/I;->h:Ljava/lang/Object;

    check-cast v0, LJ0/m;

    const/4 v1, 0x7

    iget v0, v0, LJ0/m;->d:I

    invoke-static {v0, v1}, LJ0/o;->a(II)Z

    move-result v1

    if-nez v1, :cond_1

    const/16 v1, 0x8

    invoke-static {v0, v1}, LJ0/o;->a(II)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lo/I;->i:Ljava/lang/Object;

    check-cast v0, LA/h;

    invoke-virtual {v0}, LA/h;->i()LT2/x;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v1, Lq2/y;->a:Lq2/y;

    check-cast v0, LT2/E;

    invoke-virtual {v0, v1}, LT2/E;->j(Ljava/lang/Object;)Z

    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lo/I;->h:Ljava/lang/Object;

    check-cast v0, Lo/E;

    iget-object v1, v0, Lo/E;->d:Ljava/lang/Float;

    iget-object v2, p0, Lo/I;->f:Ljava/lang/Object;

    move-object v6, v2

    check-cast v6, Ljava/lang/Float;

    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, p0, Lo/I;->g:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, Ljava/lang/Float;

    if-eqz v1, :cond_2

    iget-object v1, v0, Lo/E;->e:Ljava/lang/Float;

    invoke-virtual {v7, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :cond_2
    iput-object v6, v0, Lo/E;->d:Ljava/lang/Float;

    iput-object v7, v0, Lo/E;->e:Ljava/lang/Float;

    iget-object v1, p0, Lo/I;->i:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, Lo/D;

    new-instance v1, Lo/Z;

    sget-object v5, Lo/o0;->a:Lo/n0;

    const/4 v8, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    iput-object v1, v0, Lo/E;->g:Lo/Z;

    iget-object v1, v0, Lo/E;->k:Lo/H;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, v1, Lo/H;->b:LJ/j0;

    invoke-virtual {v1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lo/E;->h:Z

    const/4 v1, 0x1

    iput-boolean v1, v0, Lo/E;->i:Z

    :cond_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
