.class public final Lh1/S;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lw2/i;

.field public final b:LQ2/n;

.field public final c:Lh1/a0;

.field public final d:Lu2/i;


# direct methods
.method public constructor <init>(LD2/e;LQ2/n;Lh1/a0;Lu2/i;)V
    .locals 1

    const-string v0, "callerContext"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Lw2/i;

    iput-object p1, p0, Lh1/S;->a:Lw2/i;

    iput-object p2, p0, Lh1/S;->b:LQ2/n;

    iput-object p3, p0, Lh1/S;->c:Lh1/a0;

    iput-object p4, p0, Lh1/S;->d:Lu2/i;

    return-void
.end method
