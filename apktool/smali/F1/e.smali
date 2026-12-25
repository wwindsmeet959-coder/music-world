.class public final synthetic LF1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LF1/e;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget v1, p0, LF1/e;->d:I

    packed-switch v1, :pswitch_data_0

    sget-object v0, Le3/e;->b:Le3/d;

    return-object v0

    :pswitch_0
    sget-object v0, Le3/r;->b:Le3/q;

    return-object v0

    :pswitch_1
    sget-object v0, Le3/n;->b:Ld3/T;

    return-object v0

    :pswitch_2
    sget-object v0, Le3/p;->b:Lb3/f;

    return-object v0

    :pswitch_3
    sget-object v0, Le3/s;->b:Lb3/f;

    return-object v0

    :pswitch_4
    sget-object v0, LW1/c;->a:LW1/a;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ArType not provided"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_6
    sget-object v0, LW1/c;->a:LW1/a;

    return-object v0

    :pswitch_7
    sget-object v1, LV1/g4;->a:Ljava/util/List;

    :pswitch_8
    return-object v0

    :pswitch_9
    sget-object v0, LV1/C0;->a:LJ/Y0;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_a
    sget-object v1, LV1/q;->a:Ljava/util/List;

    return-object v0

    :pswitch_b
    new-instance v0, LU1/n;

    invoke-direct {v0}, LU1/n;-><init>()V

    return-object v0

    :pswitch_c
    const/4 v0, 0x0

    return-object v0

    :pswitch_d
    new-instance v0, Lh3/s;

    new-instance v1, Lh3/r;

    invoke-direct {v1}, Lh3/r;-><init>()V

    invoke-direct {v0, v1}, Lh3/s;-><init>(Lh3/r;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
