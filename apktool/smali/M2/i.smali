.class public final LM2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/j;


# instance fields
.field public final synthetic a:I

.field public final b:LD2/c;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/a;LD2/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LM2/i;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LE2/m;

    iput-object p1, p0, LM2/i;->c:Ljava/lang/Object;

    iput-object p2, p0, LM2/i;->b:LD2/c;

    return-void
.end method

.method public constructor <init>(LM2/j;LD2/c;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LM2/i;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM2/i;->c:Ljava/lang/Object;

    iput-object p2, p0, LM2/i;->b:LD2/c;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    iget v0, p0, LM2/i;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LM2/p;

    invoke-direct {v0, p0}, LM2/p;-><init>(LM2/i;)V

    return-object v0

    :pswitch_0
    new-instance v0, LM2/h;

    invoke-direct {v0, p0}, LM2/h;-><init>(LM2/i;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
