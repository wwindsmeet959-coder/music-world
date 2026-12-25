.class public final Ly/x0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/B0;


# direct methods
.method public synthetic constructor <init>(Ly/B0;I)V
    .locals 0

    iput p2, p0, Ly/x0;->e:I

    iput-object p1, p0, Ly/x0;->f:Ly/B0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ly/x0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ly/x0;->f:Ly/B0;

    iget-object v1, v0, Ly/B0;->a:LJ/f0;

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v1

    iget-object v0, v0, Ly/B0;->b:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    cmpg-float v0, v1, v0

    if-gez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ly/x0;->f:Ly/B0;

    iget-object v0, v0, Ly/B0;->a:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
