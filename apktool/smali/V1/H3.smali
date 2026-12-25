.class public final synthetic LV1/H3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ld/i;


# direct methods
.method public synthetic constructor <init>(Ld/i;I)V
    .locals 0

    iput p2, p0, LV1/H3;->d:I

    iput-object p1, p0, LV1/H3;->e:Ld/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/H3;->d:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "text/plain"

    const-string v1, "*/*"

    const-string v2, "application/json"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/H3;->e:Ld/i;

    invoke-virtual {v1, v0}, Ld/i;->o(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    const-string v0, "ar-music-library.json"

    iget-object v1, p0, LV1/H3;->e:Ld/i;

    invoke-virtual {v1, v0}, Ld/i;->o(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    sget-object v0, Lg/c;->a:Lg/c;

    new-instance v1, Lf/h;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v0, v1, Lf/h;->a:Lg/d;

    iget-object v0, p0, LV1/H3;->e:Ld/i;

    invoke-virtual {v0, v1}, Ld/i;->o(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
