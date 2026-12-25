.class public final LB0/l;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/m0;


# instance fields
.field public final synthetic q:LE2/m;


# direct methods
.method public constructor <init>(LD2/c;)V
    .locals 0

    check-cast p1, LE2/m;

    iput-object p1, p0, LB0/l;->q:LE2/m;

    invoke-direct {p0}, LV/p;-><init>()V

    return-void
.end method


# virtual methods
.method public final B(LB0/i;)V
    .locals 1

    iget-object v0, p0, LB0/l;->q:LE2/m;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
