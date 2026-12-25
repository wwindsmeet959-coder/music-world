.class public final Lr/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lo/w;

.field public final b:LV/r;


# direct methods
.method public constructor <init>(Lo/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr/m;->a:Lo/w;

    sget-object p1, Landroidx/compose/foundation/gestures/a;->b:Lr/Z;

    iput-object p1, p0, Lr/m;->b:LV/r;

    return-void
.end method
