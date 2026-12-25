.class public final synthetic LV1/P1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LV1/P1;->d:I

    iput-object p1, p0, LV1/P1;->e:LV1/S2;

    iput-object p2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/P1;->d:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "artworkTransition"

    iget-object v1, p0, LV1/P1;->e:LV1/S2;

    iget-object v2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LV1/S2;->m0(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    const-string v0, "lyricStyle"

    iget-object v1, p0, LV1/P1;->e:LV1/S2;

    iget-object v2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LV1/S2;->m0(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    const-string v0, "quality"

    iget-object v1, p0, LV1/P1;->e:LV1/S2;

    iget-object v2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LV1/S2;->m0(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    const-string v0, "artist"

    iget-object v1, p0, LV1/P1;->e:LV1/S2;

    iget-object v2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    const-string v0, "lyricStyle"

    iget-object v1, p0, LV1/P1;->e:LV1/S2;

    iget-object v2, p0, LV1/P1;->f:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LV1/S2;->m0(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
