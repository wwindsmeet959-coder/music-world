.class public final Ly/o;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/G0;


# direct methods
.method public synthetic constructor <init>(Ly/G0;I)V
    .locals 0

    iput p2, p0, Ly/o;->e:I

    iput-object p1, p0, Ly/o;->f:Ly/G0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ly/o;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ly/o;->f:Ly/G0;

    iget-object v1, v0, Ly/G0;->c:LD0/g;

    iget-object v0, v0, Ly/G0;->b:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD0/G;

    if-eqz v0, :cond_0

    iget-object v0, v0, LD0/G;->a:LD0/F;

    if-eqz v0, :cond_0

    iget-object v0, v0, LD0/F;->a:LD0/g;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ly/o;->f:Ly/G0;

    if-eqz v0, :cond_1

    new-instance v1, Ly/o;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Ly/o;-><init>(Ly/G0;I)V

    invoke-virtual {v1}, Ly/o;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Ly/o;->f:Ly/G0;

    if-eqz v0, :cond_2

    new-instance v1, Ly/o;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Ly/o;-><init>(Ly/G0;I)V

    invoke-virtual {v1}, Ly/o;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
