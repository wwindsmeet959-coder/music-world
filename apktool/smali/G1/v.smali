.class public final synthetic LG1/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ls0/Q;


# direct methods
.method public synthetic constructor <init>(Ls0/Q;I)V
    .locals 0

    iput p2, p0, LG1/v;->d:I

    iput-object p1, p0, LG1/v;->e:Ls0/Q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LG1/v;->d:I

    check-cast p1, Ls0/P;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LG1/v;->e:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LG1/v;->e:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
