.class public final Landroidx/room/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LP1/n;

.field public final c:Ljava/util/ArrayList;

.field public final d:I

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lu1/c;LP1/n;Ljava/util/ArrayList;ILjava/util/LinkedHashSet;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0

    const-string p2, "context"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p2, "migrationContainer"

    invoke-static {p2, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p2, "journalMode"

    invoke-static {p5, p2}, LB/j;->s(ILjava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/i;->a:Landroid/content/Context;

    iput-object p3, p0, Landroidx/room/i;->b:LP1/n;

    iput-object p4, p0, Landroidx/room/i;->c:Ljava/util/ArrayList;

    iput p5, p0, Landroidx/room/i;->d:I

    iput-object p7, p0, Landroidx/room/i;->e:Ljava/util/ArrayList;

    iput-object p8, p0, Landroidx/room/i;->f:Ljava/util/ArrayList;

    return-void
.end method
