.class public final Ly/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lv0/I0;

.field public b:Ly/Z;

.field public c:La0/h;


# direct methods
.method public constructor <init>(Lv0/I0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/Y;->a:Lv0/I0;

    return-void
.end method


# virtual methods
.method public final a()Ly/Z;
    .locals 1

    iget-object v0, p0, Ly/Y;->b:Ly/Z;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "keyboardActions"

    invoke-static {v0}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
