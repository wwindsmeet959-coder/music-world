.class public abstract Lo0/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lo0/i;

    sget-object v1, Lr2/t;->d:Lr2/t;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lo0/i;-><init>(Ljava/util/List;LA/A;)V

    sput-object v0, Lo0/w;->a:Lo0/i;

    return-void
.end method

.method public static final a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;
    .locals 3

    new-instance v0, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-direct {v0, p1, v2, p2, v1}, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;-><init>(Ljava/lang/Object;Ljava/lang/Object;LD2/e;I)V

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method
