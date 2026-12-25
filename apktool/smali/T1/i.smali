.class public final LT1/i;
.super LT1/d;
.source "SourceFile"


# instance fields
.field public final a:LT1/l;

.field public final b:LT1/i;

.field public final c:Lo2/c;


# direct methods
.method public constructor <init>(LT1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p0, p0, LT1/i;->b:LT1/i;

    iput-object p1, p0, LT1/i;->a:LT1/l;

    new-instance p1, LT1/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lo2/a;->a(Lo2/c;)Lo2/c;

    move-result-object p1

    iput-object p1, p0, LT1/i;->c:Lo2/c;

    return-void
.end method
