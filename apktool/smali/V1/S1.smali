.class public final synthetic LV1/S1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LD2/c;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;LD2/c;)V
    .locals 0

    iput p1, p0, LV1/S1;->d:I

    iput-object p3, p0, LV1/S1;->e:LD2/c;

    iput-object p2, p0, LV1/S1;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/S1;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/S1;->e:LD2/c;

    iget-object v1, p0, LV1/S1;->f:Ljava/lang/String;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/S1;->e:LD2/c;

    iget-object v1, p0, LV1/S1;->f:Ljava/lang/String;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
