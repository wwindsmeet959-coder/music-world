.class public final LO0/k;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LO0/l;


# direct methods
.method public synthetic constructor <init>(LO0/l;I)V
    .locals 0

    iput p2, p0, LO0/k;->e:I

    iput-object p1, p0, LO0/k;->f:LO0/l;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LO0/k;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LO0/k;->f:LO0/l;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LO0/k;->f:LO0/l;

    invoke-interface {v0}, LO0/l;->a()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
