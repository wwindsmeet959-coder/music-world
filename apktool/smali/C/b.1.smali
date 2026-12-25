.class public final LC/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LC/n;


# direct methods
.method public synthetic constructor <init>(LC/n;I)V
    .locals 0

    iput p2, p0, LC/b;->e:I

    iput-object p1, p0, LC/b;->f:LC/n;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LC/b;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC/b;->f:LC/n;

    invoke-interface {v0}, LC/n;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, La/a;->t0(J)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC/b;->f:LC/n;

    invoke-interface {v0}, LC/n;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, La/a;->t0(J)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
