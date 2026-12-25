.class public abstract LI/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lx/d;

.field public static final b:Lx/d;

.field public static final c:Lx/d;

.field public static final d:Lx/d;

.field public static final e:Lx/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide/high16 v0, 0x403c000000000000L    # 28.0

    double-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    sput-object v0, LI/h;->a:Lx/d;

    const-wide/high16 v0, 0x4010000000000000L    # 4.0

    double-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    sput-object v0, LI/h;->b:Lx/d;

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    double-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    sput-object v0, LI/h;->c:Lx/d;

    const-wide/high16 v0, 0x4028000000000000L    # 12.0

    double-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    sput-object v0, LI/h;->d:Lx/d;

    const-wide/high16 v0, 0x4020000000000000L    # 8.0

    double-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    sput-object v0, LI/h;->e:Lx/d;

    return-void
.end method
