.class public final Lv0/j0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ly/b0;La0/p;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lv0/j0;->e:I

    .line 1
    iput-object p1, p0, Lv0/j0;->g:Ljava/lang/Object;

    iput-object p2, p0, Lv0/j0;->h:Ljava/lang/Object;

    iput-boolean p3, p0, Lv0/j0;->f:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ZLx1/e;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lv0/j0;->e:I

    .line 2
    iput-boolean p1, p0, Lv0/j0;->f:Z

    iput-object p2, p0, Lv0/j0;->g:Ljava/lang/Object;

    iput-object p3, p0, Lv0/j0;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lv0/j0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lv0/j0;->g:Ljava/lang/Object;

    check-cast v0, Ly/b0;

    invoke-virtual {v0}, Ly/b0;->b()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, p0, Lv0/j0;->h:Ljava/lang/Object;

    check-cast v0, La0/p;

    invoke-virtual {v0}, La0/p;->b()V

    goto :goto_0

    :cond_0
    iget-boolean v1, p0, Lv0/j0;->f:Z

    if-nez v1, :cond_1

    iget-object v0, v0, Ly/b0;->c:Lv0/I0;

    if-eqz v0, :cond_1

    check-cast v0, Lv0/g0;

    invoke-virtual {v0}, Lv0/g0;->b()V

    :cond_1
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    iget-boolean v0, p0, Lv0/j0;->f:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lv0/j0;->g:Ljava/lang/Object;

    check-cast v0, Lx1/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Lv0/j0;->h:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const-string v2, "key"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v0, Lx1/e;->a:Lk/f;

    invoke-virtual {v0, v1}, Lk/f;->g(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
